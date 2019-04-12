package todo.screens;

import com.badlogic.gdx.Screen;

import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.playback.PlaybackControls;
import todo.entities.Entity;

public interface RoomScreen extends Screen {
    ProgramUI getProgramUI();

    PlaybackControls getPlaybackControls();

    void addEntity(Entity entity);

    void removeEntity(Entity entity);
}
