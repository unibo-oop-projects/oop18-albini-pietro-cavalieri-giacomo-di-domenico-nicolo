package todo.drawables;

import java.util.HashMap;
import java.util.Map;

import todo.drawables.level.DrawableFloor;
import todo.drawables.level.DrawableInputBelt;
import todo.drawables.level.DrawableMemoryArea;
import todo.drawables.level.DrawableOutputBelt;
import todo.drawables.level.DrawablePlayer;
import todo.drawables.level.DrawableValueBox;
import todo.entities.Entity;
import todo.entities.EntityVisitor;
import todo.entities.level.Floor;
import todo.entities.level.InputBelt;
import todo.entities.level.MemoryArea;
import todo.entities.level.OutputBelt;
import todo.entities.level.Player;
import todo.entities.level.ValueBox;

/**
 * This class is an implementation of the {@link DrawableFactory}. It uses the
 * {@link EntityVisitor} to visit each entity and get its corresponding
 * {@link Drawable}.
 */
public final class DrawableFactoryImpl implements DrawableFactory {
    private final Map<Entity, Drawable<? extends Entity>> drawableEntities;
    private final EntityVisitor<Drawable<? extends Entity>> visitor;

    public DrawableFactoryImpl() {
        this.drawableEntities = new HashMap<>();
        this.visitor = getVisitor();
    }

    @Override
    public Drawable<? extends Entity> fromEntity(final Entity entity) {
        if (this.drawableEntities.containsKey(entity)) {
            return this.drawableEntities.get(entity);
        } else {
            Drawable<? extends Entity> drawable;
            if (!entity.getParent().isPresent()) {
                // The entity has no parent
                drawable = entity.visit(this.visitor);
            } else {
                // The entity has a parent, call recursively to get its drawable representation
                final Drawable<? extends Entity> parentDrawable = fromEntity(entity.getParent().get());
                drawable = entity.visit(this.visitor);
                drawable.setParent(parentDrawable);
            }
            this.drawableEntities.put(entity, drawable);
            return drawable;
        }
    }

    private EntityVisitor<Drawable<? extends Entity>> getVisitor() {
        return new EntityVisitor<Drawable<? extends Entity>>() {
            @Override
            public Drawable<? extends Entity> visit(final InputBelt belt) {
                return new DrawableInputBelt(belt);
            }

            @Override
            public Drawable<? extends Entity> visit(final OutputBelt belt) {
                return new DrawableOutputBelt(belt);
            }

            @Override
            public Drawable<? extends Entity> visit(final Player player) {
                return new DrawablePlayer(player);
            }

            @Override
            public Drawable<? extends Entity> visit(final MemoryArea area) {
                return new DrawableMemoryArea(area);
            }

            @Override
            public Drawable<? extends Entity> visit(final ValueBox box) {
                return new DrawableValueBox(box);
            }

            @Override
            public Drawable<? extends Entity> visit(final Floor floor) {
                return new DrawableFloor(floor);
            }
        };
    }
}
