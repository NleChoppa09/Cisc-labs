/**
 * Draws a right-pointing ASCII arrow extending BasicShape.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class RightArrow extends BasicShape
{
    private int tail;
    private int width;

    /**
     * Creates a default RightArrow (xAdj=0, yAdj=0, tail=5, width=5).
     */
    public RightArrow()
    {
        super(0, 0);
        setArrowDim(5, 5);
    }

    /**
     * Creates a RightArrow with custom offsets and dimensions.
     *
     * @param xAdj horizontal offset
     * @param yAdj vertical offset
     * @param tail tail length
     * @param width arrowhead height (adjusted to odd if even)
     */
    public RightArrow(int xAdj, int yAdj, int tail, int width)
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
     * Draws the right-pointing arrow to standard output.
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
                drawTail(tail);
                System.out.print("*");
                drawSpaces(headSpan);
                System.out.println("*");
            }
            else
            {
                drawSpaces(tail);
                System.out.print("*");
                if (headSpan > 0)
                {
                    drawSpaces(headSpan * 2 - 1);
                    System.out.println("*");
                }
                else
                {
                    System.out.println();
                }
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