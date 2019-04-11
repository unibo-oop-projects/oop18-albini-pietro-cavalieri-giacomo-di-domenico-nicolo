package todo.screens;

import com.badlogic.gdx.Screen;

import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.playback.PlaybackControls;

public interface RoomScreen extends Screen {
    ProgramUI getProgramUI();

    PlaybackControls getPlaybackControls();
}
