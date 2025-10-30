package com.example.mapafamiliar;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.Arrays;
import java.util.List;

public class GoogleMapFragment extends Fragment implements OnMapReadyCallback {

	private GoogleMap googleMap;

	private static class FamilyMember {
		final String name;
		final double lat;
		final double lon;
		final String note;
		FamilyMember(String name, double lat, double lon) { this(name, lat, lon, null); }
		FamilyMember(String name, double lat, double lon, String note) {
			this.name = name; this.lat = lat; this.lon = lon; this.note = note;
		}
	}

	@Nullable
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_map, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		SupportMapFragment mapFragment = new SupportMapFragment();
		getChildFragmentManager()
			.beginTransaction()
			.replace(R.id.map, mapFragment)
			.commitNow();
		mapFragment.getMapAsync(this);
	}

	@Override
	public void onMapReady(@NonNull GoogleMap map) {
		this.googleMap = map;
		LatLng santaCruz = new LatLng(-17.7833, -63.1821);
		map.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 14.5f));

		map.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
			@Override public View getInfoWindow(@NonNull Marker marker) { return null; }
			@Override public View getInfoContents(@NonNull Marker marker) {
				View v = LayoutInflater.from(requireContext()).inflate(R.layout.infowindow_family, null);
				TextView title = v.findViewById(R.id.title);
				TextView subtitle = v.findViewById(R.id.subtitle);
				title.setText(marker.getTitle());
				Object tag = marker.getTag();
				if (tag instanceof String && !((String) tag).isEmpty()) {
					subtitle.setText((String) tag);
					subtitle.setVisibility(View.VISIBLE);
				} else {
					subtitle.setVisibility(View.GONE);
				}
				return v;
			}
		});

		List<FamilyMember> family = Arrays.asList(
			new FamilyMember("Tía Marcela", -17.771950, -63.208627),
			new FamilyMember("Tío Ale", -17.736282, -63.149078),
			new FamilyMember("Mami Nena", -15.901003, -63.185374),
			new FamilyMember("Tía Carlita", -15.900948, -63.184121),
			new FamilyMember("Tía Katia", 40.361327, -3.692119),
			new FamilyMember("Tía Yesenia", 34.983366, 136.871413),
			new FamilyMember("Tío Guillermo", -11.027823, -66.036793),
			new FamilyMember("Tía Adolfina", -17.767458, -63.183588),
			new FamilyMember("Tía Claudia", -17.786483, -63.218878),
			new FamilyMember("Yuvinka", -17.773923, -63.178116),
			new FamilyMember("Fernando", -17.351200, -63.402730, "Hermano")
		);

		List<Integer> pastelIcons = Arrays.asList(
			R.drawable.ic_marker_pastel_pink,
			R.drawable.ic_marker_pastel_blue,
			R.drawable.ic_marker_pastel_green,
			R.drawable.ic_marker_pastel_purple,
			R.drawable.ic_marker_pastel_orange,
			R.drawable.ic_marker_pastel_teal
		);

		int index = 0;
		for (FamilyMember m : family) {
			LatLng pos = new LatLng(m.lat, m.lon);
			int res = pastelIcons.get(index % pastelIcons.size());
			BitmapDescriptor icon = bitmapFromVector(res);
			Marker marker = map.addMarker(new MarkerOptions().position(pos).title(m.name).icon(icon));
			if (marker != null && m.note != null) marker.setTag(m.note);
			index++;
		}
	}

	private BitmapDescriptor bitmapFromVector(int resId) {
		var drawable = AppCompatResources.getDrawable(requireContext(), resId);
		if (drawable == null) return BitmapDescriptorFactory.defaultMarker();
		Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
		Canvas canvas = new Canvas(bitmap);
		drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
		drawable.draw(canvas);
		return BitmapDescriptorFactory.fromBitmap(bitmap);
	}
}
