/**
 * Draws a left-pointing ASCII arrow extending BasicShape.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class LeftArrow extends BasicShape
{
    private int tail;
    private int width;

    /**
     * Creates a default LeftArrow (xAdj=0, yAdj=0, tail=5, width=5).
     */
    public LeftArrow()
    {
        super(0, 0);
        setArrowDim(5, 5);
    }

    /**
     * Creates a LeftArrow with custom offsets and dimensions.
     *
     * @param xAdj horizontal offset
     * @param yAdj vertical offset
     * @param tail tail length
     * @param width arrowhead height (adjusted to odd if even)
     */
    public LeftArrow(int xAdj, int yAdj, int tail, int width)
    {
        super(xAdj, yAdj);
        setArrowDim(tail, width);
    }

    /**
     * Sets the tail length and arrowhead width (bumping even width by +1).
     *
     * @param tail tail length
     * @param width arrowhead height
     */
    public void setArrowDim(int tail, int width)
    {
        this.tail = Math.max(1, tail);
        int w = Math.max(3, width);
        if (w % 2 == 0)
        {
            w += 1;
        }
        this.width = w;
    }

    /**
     * Draws the left-pointing arrow to standard output.
     */
    public void drawShape()
    {
        int mid = width / 2;
        int xOffset = getXAdj();

        for (int row = 0; row < width; row++)
        {
            drawSpaces(xOffset);

            int distFromMid = Math.abs(row - mid);
            int headSpan = mid - distFromMid;

            if (row == mid)
            {
                System.out.print("*");
                drawSpaces(headSpan);
                System.out.print("*");
                drawTail(tail);
                System.out.println();
            }
            else
            {
                if (headSpan > 0)
                {
                    drawSpaces(headSpan);
                    System.out.print("*");
                    drawSpaces(headSpan * 2 - 1);
                }
                else
                {
                    drawSpaces(mid);
                }
                System.out.println("*");
            }
        }
    }

    private void drawTail(int length)
    {
        for (int i = 0; i < length; i++)
        {
            System.out.print("*");
        }
    }

    private void drawSpaces(int count)
    {
        for (int i = 0; i < count; i++)
        {
            System.out.print(" ");
        }
    }
}