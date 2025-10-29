package com.example.mapafamiliar;

import android.app.Application;
import android.content.Context;

import org.osmdroid.config.Configuration;

public class ZApp extends Application {
	@Override
	public void onCreate() {
		super.onCreate();
		Context ctx = getApplicationContext();
		Configuration.getInstance().load(ctx, ctx.getSharedPreferences("osmdroid", MODE_PRIVATE));
		Configuration.getInstance().setUserAgentValue(getPackageName());
		Configuration.getInstance().setOsmdroidBasePath(ctx.getCacheDir());
		Configuration.getInstance().setOsmdroidTileCache(ctx.getCacheDir());
		// Stability tuning for low-end devices
		Configuration.getInstance().setTileDownloadThreads((short) 1);
		Configuration.getInstance().setTileDownloadMaxQueueSize((short) 10);
		Configuration.getInstance().setCacheMapTileCount((short) 24);
		Configuration.getInstance().setCacheMapTileOvershoot((short) 12);
		Configuration.getInstance().setExpirationOverrideDuration(7L * 24L * 60L * 60L * 1000L);
	}
}
