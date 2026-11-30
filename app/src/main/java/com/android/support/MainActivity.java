
package com.android.support;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import com.android.customlgl.Main;

public class MainActivity extends Activity {

    public String GameActivity = "com.unity3d.player.UnityPlayerActivity";
    public boolean hasLaunched = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!hasLaunched) {
            try {
                hasLaunched = true;

                startActivity(new Intent(
                    MainActivity.this,
                    Class.forName(GameActivity)
                ));

                Main.Start(this);
                return;

            } catch (ClassNotFoundException e) {
                Log.e("Mod_menu", "Game activity does not exist", e);
            }
        }

        Main.Start(this);
    }
}
