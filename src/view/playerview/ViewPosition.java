package view.playerview;

import java.awt.Dimension;
import java.awt.Point;
import java.util.Collections;
import java.util.Iterator;
import java.util.stream.Stream;

import controller.gameoptions.Modality;
import utilities.Utilities;

/**
 * 
 * Utility class that allows to position PlayerView according to game's modality.
 *
 */
public final class ViewPosition {

    private static Iterator<Position> positions = Collections.emptyIterator();

    private ViewPosition() {
    }
    /**
     * Create the different positions according to the actual game's modality.
     * @param modality the game's modality
     */
    public static void createPositions(final Modality modality) {
        if (modality != Modality.SIMULATION) {
            positions = (modality == Modality.SINGLE_PLAYER  ? Stream.of(Position.CENTER).iterator() : Stream.of(Position.LEFT, Position.RIGHT).iterator()); 
        }
    }
    /**
     * Obtain the Point to place the PlayerView.
     * @param childrenDimension the dimension of the PlayerView
     * @return the Point
     */
    public static Point getPoint(final Dimension childrenDimension) {
        Utilities.requireNonNull(childrenDimension);
        if (!positions.hasNext()) {
            throw new UnsupportedOperationException();
        }
        final Position parent = positions.next();
        final Point newPoint = new Point(parent.point);
        newPoint.translate((parent.dimension.width - childrenDimension.width) / 2, (parent.dimension.height - childrenDimension.height) / 2);
        return newPoint;
    }

    private enum Position {

        CENTER(Utilities.getScreenDimension(), new Point()),
        LEFT(splittedScreen(), new Point()),
        RIGHT(splittedScreen(), new Point(splittedScreen().width, 0));

        private final Dimension dimension;
        private final Point point;

        Position(final Dimension dimension, final Point point) {
            this.point = point;
            this.dimension = dimension;
        }

        private static Dimension splittedScreen() {
            final Dimension dimension = Utilities.getScreenDimension();
            return new Dimension(dimension.width / 2, dimension.height);
        }

    }
}
