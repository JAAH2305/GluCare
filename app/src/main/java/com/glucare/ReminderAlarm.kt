package com.glucare

import android.app.*
import android.content.*
import android.os.Build
import com.glucare.ui.screens.ReminderItem
import java.util.*
import java.text.SimpleDateFormat

object ReminderAlarm {
    private const val CHANNEL = "glucare_reminders"
    fun channel(context: Context) { if(Build.VERSION.SDK_INT >= 26) context.getSystemService(NotificationManager::class.java).createNotificationChannel(NotificationChannel(CHANNEL,"GluCare reminders",NotificationManager.IMPORTANCE_HIGH)) }
    private fun intent(context: Context, item: ReminderItem) = Intent(context, ReminderReceiver::class.java).putExtra("id",item.id).putExtra("title",item.name).putExtra("time",item.time).putExtra("repeat",item.repeat).putExtra("days",item.days).putExtra("before",item.reminderBefore)
    fun cancel(context: Context,id: Int) { val p=PendingIntent.getBroadcast(context,id,Intent(context,ReminderReceiver::class.java),PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE); if(p!=null) { context.getSystemService(AlarmManager::class.java).cancel(p); p.cancel() } }
    fun schedule(context: Context,item: ReminderItem) {
        cancel(context,item.id); if(!item.enabled) return
        val parsed=runCatching { SimpleDateFormat("hh:mm a",Locale.US).parse(item.time) }.getOrNull() ?: return
        val clock=Calendar.getInstance().apply { time=parsed }; val now=System.currentTimeMillis()
        val before=Regex("\\d+").find(item.reminderBefore)?.value?.toIntOrNull() ?: 0
        val days=item.days.split(",").map { it.trim() }
        val next=(0..7).map { offset -> Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR,offset); set(Calendar.HOUR_OF_DAY,clock.get(Calendar.HOUR_OF_DAY)); set(Calendar.MINUTE,clock.get(Calendar.MINUTE)); set(Calendar.SECOND,0); set(Calendar.MILLISECOND,0) } }.firstOrNull { c -> (item.repeat!="Every week" || SimpleDateFormat("EEE",Locale.US).format(c.time) in days) && c.timeInMillis-before*60000L>now } ?: return
        val pending=PendingIntent.getBroadcast(context,item.id,intent(context,item),PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val manager=context.getSystemService(AlarmManager::class.java); val trigger=next.timeInMillis-before*60000L
        if(Build.VERSION.SDK_INT<31 || manager.canScheduleExactAlarms()) manager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,trigger,pending) else manager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,trigger,pending)
    }
    fun notify(context: Context,id:Int,title:String) { channel(context); val builder=if(Build.VERSION.SDK_INT>=26) Notification.Builder(context,CHANNEL) else Notification.Builder(context); val open=PendingIntent.getActivity(context,0,Intent(context,MainActivity::class.java),PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE); try { context.getSystemService(NotificationManager::class.java).notify(id,builder.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("GluCare reminder").setContentText(title).setContentIntent(open).setAutoCancel(true).build()) } catch(_:SecurityException) {} }
}
class ReminderReceiver: BroadcastReceiver() { override fun onReceive(context: Context,intent: Intent) { val id=intent.getIntExtra("id",0); val title=intent.getStringExtra("title").orEmpty(); ReminderAlarm.notify(context,id,title); val repeat=intent.getStringExtra("repeat").orEmpty(); if(repeat!="Once") ReminderAlarm.schedule(context,ReminderItem(id,"🔔",title,intent.getStringExtra("time").orEmpty(),repeat,intent.getStringExtra("days").orEmpty(),intent.getStringExtra("before").orEmpty())) } }
