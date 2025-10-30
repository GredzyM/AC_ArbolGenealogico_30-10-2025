plugins {
	id("com.android.application")
}

android {
	namespace = "com.example.mapafamiliar"
	compileSdk = 35

	defaultConfig {
		applicationId = "com.example.mapafamiliar"
		minSdk = 24
		targetSdk = 35
		versionCode = 1
		versionName = "1.0"

		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
	}

	buildTypes {
		release {
			isMinifyEnabled = false
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
		}
		debug {
			isMinifyEnabled = false
		}
	}

	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_17
		targetCompatibility = JavaVersion.VERSION_17
	}

	buildFeatures {
		buildConfig = true
	}
}

configurations.all {
	// Avoid class duplication by excluding the standalone listenablefuture JAR
	exclude(group = "com.google.guava", module = "listenablefuture")
	// Keep tests' own JUnit/Hamcrest out of runtime classpath
	exclude(group = "junit", module = "junit")
	exclude(group = "org.hamcrest", module = "hamcrest-core")
}

dependencies {
	implementation("com.google.android.gms:play-services-maps:18.2.0")

	// Provide Guava's ListenableFuture implementation explicitly
	implementation("com.google.guava:guava:32.1.3-android")
	// Provide AndroidX concurrent futures (ResolvableFuture)
	implementation("androidx.concurrent:concurrent-futures:1.1.0")

	implementation("androidx.appcompat:appcompat:1.7.0")
	implementation("com.google.android.material:material:1.12.0")
	implementation("androidx.constraintlayout:constraintlayout:2.1.4")
	implementation("androidx.fragment:fragment:1.8.4")
    implementation(libs.play.services.maps)

    testImplementation("junit:junit:4.13.2")
	androidTestImplementation("androidx.test.ext:junit:1.2.1")
	androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}