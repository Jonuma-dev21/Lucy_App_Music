classDiagram
direction TB

%% =========================
%% PRESENTATION - NAVIGATION
%% =========================

class MusicAppActivity {
    onCreate()
}

class MusicApp {
    Scaffold
}

class NavGraph {
    NavHost
}

class HomeScreen
class SearchScreen
class FavoriteScreen
class TrackDetailScreen

%% =========================
%% NAVIGATION FLOW
%% =========================

MusicAppActivity --> MusicApp : launches
MusicApp --> NavGraph : hosts

NavGraph --> HomeScreen
NavGraph --> SearchScreen
NavGraph --> FavoriteScreen

HomeScreen --> TrackDetailScreen : onTrackClick
SearchScreen --> TrackDetailScreen : onTrackClick
FavoriteScreen --> TrackDetailScreen : onTrackClick

%% =========================
%% CONSTRAINT
%% =========================
TrackDetailScreen ..> HomeScreen : accessed from
TrackDetailScreen ..> SearchScreen : accessed from
TrackDetailScreen ..> FavoriteScreen : accessed from

