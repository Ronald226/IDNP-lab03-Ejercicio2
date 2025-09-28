package com.example.batterymonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.util.Log;
import android.widget.Toast;

public class BatteryReceiver  extends BroadcastReceiver {

    private static final String TAG = "BatteryReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);

        String statusString = "";
        switch (status) {
            case BatteryManager.BATTERY_STATUS_CHARGING:
                statusString = "Cargando";
                break;
            case BatteryManager.BATTERY_STATUS_FULL:
                statusString = "Carga completa";
                break;
            case BatteryManager.BATTERY_STATUS_DISCHARGING:
                statusString = "Descargando";
                break;
            case BatteryManager.BATTERY_STATUS_NOT_CHARGING:
                statusString = "Sin cargar";
                break;
            default:
                statusString = "Desconocido";
                break;
        }

        String message = "Nivel bateria: " + level + "% - Estado: " + statusString;
        Log.d(TAG, message);
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
