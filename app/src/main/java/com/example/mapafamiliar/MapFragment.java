package com.example.mapafamiliar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;

import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.ScaleBarOverlay;

import java.util.Arrays;
import java.util.List;

public class MapFragment extends Fragment {

	private MapView mapView;

	private static class FamilyMember {
		final String name;
		final double lat;
		final double lon;
		final String note;
		FamilyMember(String name, double lat, double lon) {
			this(name, lat, lon, null);
		}
		FamilyMember(String name, double lat, double lon, String note) {
			this.name = name;
			this.lat = lat;
			this.lon = lon;
			this.note = note;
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
		mapView = view.findViewById(R.id.map);
		mapView.setTileSource(TileSourceFactory.MAPNIK);
		mapView.setMultiTouchControls(true);

		GeoPoint santaCruz = new GeoPoint(-17.7833, -63.1821);
		mapView.getController().setZoom(14.5);
		mapView.getController().setCenter(santaCruz);

		ScaleBarOverlay scaleBar = new ScaleBarOverlay(mapView);
		scaleBar.setEnableAdjustLength(true);
		mapView.getOverlays().add(scaleBar);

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
			Marker marker = new Marker(mapView);
			marker.setPosition(new GeoPoint(m.lat, m.lon));
			marker.setTitle(m.name);
			if (m.note != null) marker.setSubDescription(m.note);
			marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
			int iconRes = pastelIcons.get(index % pastelIcons.size());
			marker.setIcon(AppCompatResources.getDrawable(requireContext(), iconRes));
			marker.setInfoWindow(new FamilyInfoWindow(mapView));
			mapView.getOverlays().add(marker);
			index++;
		}
	}

	@Override
	public void onResume() {
		super.onResume();
		mapView.onResume();
	}

	@Override
	public void onPause() {
		super.onPause();
		mapView.onPause();
	}
}
