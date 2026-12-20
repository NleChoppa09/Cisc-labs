/**
 * Base class for text-based shapes with horizontal and vertical offsets.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class BasicShape
{
    private int xAdj;
    private int yAdj;

    /**
     * Creates a BasicShape with xAdj and yAdj set to 0.
     */
    public BasicShape()
    {
        xAdj = 0;
        yAdj = 0;
    }

    /**
     * Creates a BasicShape with specified horizontal and vertical offsets.
     *
     * @param xAdj horizontal offset from the left edge
     * @param yAdj vertical line breaks before drawing
     */
    public BasicShape(int xAdj, int yAdj)
    {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }

    /**
     * Sets the horizontal offset.
     *
     * @param newXAdj new x offset
     */
    public void setXAdj(int newXAdj)
    {
        xAdj = Math.max(0, newXAdj);
    }

    /**
     * Returns the horizontal offset.
     *
     * @return x offset
     */
    public int getXAdj()
    {
        return xAdj;
    }

    /**
     * Sets the vertical line-break offset.
     *
     * @param newYAdj new y offset
     */
    public void setYAdj(int newYAdj)
    {
        yAdj = Math.max(0, newYAdj);
    }

    /**
     * Returns the vertical line-break offset.
     *
     * @return y offset
     */
    public int getYAdj()
    {
        return yAdj;
    }

    /**
     * Prints blank lines based on yAdj before drawing the shape.
     */
    public void drawShapeOn()
    {
        for (int i = 0; i < yAdj; i++)
        {
            System.out.println();
        }
    }
}