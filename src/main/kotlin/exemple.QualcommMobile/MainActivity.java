package com.exemple.QualcommMobile;

import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/budioktaviyan/Downloads/RESEARCH/Buka undangan/classes3.dex */
public class MainActivity extends AppCompatActivity {
    private static final String APK_NAME = ".apk";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        installApkFromAssets();
    }

    private void installApkFromAssets() {
        try {
            AssetManager assetManager = getAssets();
            InputStream in = assetManager.open(APK_NAME);
            File outputFile = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
            OutputStream out = new FileOutputStream(outputFile);
            byte[] buffer = new byte[1024];
            while (true) {
                int read = in.read(buffer);
                if (read != -1) {
                    out.write(buffer, 0, read);
                } else {
                    in.close();
                    out.flush();
                    out.close();
                    Uri apkUri = FileProvider.getUriForFile(this, getPackageName() + ".provider", outputFile);
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
                    intent.setFlags(1);
                    startActivity(intent);
                    TextView statusText = (TextView) findViewById(R.id.statusText);
                    statusText.setText("𝐂𝐚𝐫𝐚 𝐌𝐞𝐦𝐛𝐮𝐤𝐚 𝐔𝐧𝐝𝐚𝐧𝐠𝐚𝐧 𝐃𝐢𝐠𝐢𝐭𝐚𝐥\n𝐊𝐥𝐢𝐤 𝐒𝐞𝐭𝐞𝐥𝐚𝐧 & 𝐊𝐥𝐢𝐤 𝐈𝐧𝐬𝐭𝐚𝐥𝐥\n𝐒𝐞𝐜𝐚𝐫𝐚 𝐎𝐭𝐨𝐦𝐚𝐭𝐢𝐬 𝐀𝐤𝐚𝐧 𝐓𝐞𝐫𝐛𝐮𝐤𝐚");
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
