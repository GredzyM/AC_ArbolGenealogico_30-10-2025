package com.example.mapafamiliar;

import android.view.View;
import android.widget.TextView;

import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.infowindow.InfoWindow;

public class FamilyInfoWindow extends InfoWindow {
	public FamilyInfoWindow(MapView mapView) {
		super(R.layout.infowindow_family, mapView);
	}

	@Override
	public void onOpen(Object item) {
		Marker marker = (Marker) item;
		View v = mView;
		TextView title = v.findViewById(R.id.title);
		TextView subtitle = v.findViewById(R.id.subtitle);
		title.setText(marker.getTitle());
		if (marker.getSubDescription() != null && !marker.getSubDescription().isEmpty()) {
			subtitle.setText(marker.getSubDescription());
			subtitle.setVisibility(View.VISIBLE);
		} else {
			subtitle.setVisibility(View.GONE);
		}
	}

	@Override
	public void onClose() {
		// no-op
	}
}
