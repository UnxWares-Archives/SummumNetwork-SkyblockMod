package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.icons.IconComponent;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;


/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class HorizontalPageSelectorComponent extends UIComponent {

    private TextComponent pageTitleComponent;
    private int currentPage, totalPages;

    public HorizontalPageSelectorComponent(UINode parentNode, double x, double y) {
        super(parentNode,
                x,
                y,
                147,
                51);
    }

    public HorizontalPageSelectorComponent(UINode parentNode, double x, double y, int totalPages) {
        super(parentNode,
                x,
                y,
                147,
                51);
        this.totalPages = totalPages;
    }

    @Override
    protected void initComponent() {
        final UIComponent arrowLeftFrame = new FrameComponent(this, 0, 0, 32, 32).centerY();
        final UIComponent pageTitleFrame = new FrameComponent(this, 0, 0, 52, 52).centerX();
        final UIComponent arrowRightFrame = new FrameComponent(this, 0, 0, 32, 32).endX().centerY();

        this.pageTitleComponent = new TextComponent(pageTitleFrame, 0, 0, String.valueOf(this.currentPage + 1), 0.066f, ColorUtils.LIGHT_GRAY.getColor());

        arrowLeftFrame.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.goToPreviousPage();
        });
        arrowRightFrame.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.goToNextPage();
        });

        arrowLeftFrame.addChildren(
                new IconComponent(arrowLeftFrame, 0, 0, 16, 16, IconComponent.Icons.ARROW_LEFT).withColor(ColorUtils.LIGHT_GRAY.getColor()).centerX().centerY());
        pageTitleFrame.addChildren(this.pageTitleComponent.centerX().centerY());
        arrowRightFrame.addChildren(
                new IconComponent(arrowLeftFrame, 0, 0, 16, 16, IconComponent.Icons.ARROW_RIGHT).withColor(ColorUtils.LIGHT_GRAY.getColor()).centerX().centerY());
        this.addChildren(arrowLeftFrame, pageTitleFrame, arrowRightFrame);
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {

    }

    private void goToPreviousPage() {
        if (this.currentPage > 0) this.changePage(--this.currentPage);
    }

    private void goToNextPage() {
        if (this.currentPage < this.totalPages - 1) this.changePage(++this.currentPage);
    }

    private void changePage(int page) {
        this.currentPage = page;
        this.pageTitleComponent.setText(String.valueOf(page + 1));
        System.out.println("Page changed !");
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
