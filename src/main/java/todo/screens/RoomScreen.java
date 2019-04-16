package todo.screens;

import com.badlogic.gdx.Screen;

import todo.drawables.Drawable;
import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.playback.PlaybackControls;
import todo.entities.Entity;

public interface RoomScreen extends Screen {
    ProgramUI getProgramUI();

    PlaybackControls getPlaybackControls();

    Drawable<? extends Entity> getDrawableOf(Entity entity);

    void reloadRoom();

    void addEntities(Entity... entities);

    void removeEntity(Entity entity);
}
