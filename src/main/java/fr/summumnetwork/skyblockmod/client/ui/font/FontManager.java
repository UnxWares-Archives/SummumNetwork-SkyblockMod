package fr.summumnetwork.skyblockmod.client.ui.font;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.util.math.vector.Matrix4f;

import java.awt.*;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;

public class FontManager {

	private final GlyphAtlas regular;
    private final GlyphAtlas bold;
    private final GlyphAtlas italic;
    private final GlyphAtlas boldItalic;
	private final float fontHeight;
    private final float stretching;
    private final float spacing;
    private final float lifting;
	private final float spaceWidth;
	private final String fontName;

	public enum Lang {
		ENG(new int[] {31, 126, 0, 0}),
		FR(new int[] { 32, 127, 192, 255 });

		private final int[] charCodes;

		Lang(int[] charCodes) {
			this.charCodes = charCodes;
		}

		public int[] getCharCodes() {
			return charCodes;
		}
	}

	public FontManager(String fileName, int size, Lang lang, boolean fractionalMetrics, float stretching, float spacing, float lifting, float spaceWidth) {
		String path = "/fonts/".concat(fileName);
		Font regularFont = null;
		Font boldFont = null;
		Font italicFont = null;
		Font boldItalicFont = null;

		try {
			regularFont = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(SkyblockMod.class.getResourceAsStream(path)))
					.deriveFont(Font.PLAIN, size);
			boldFont = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(SkyblockMod.class.getResourceAsStream(path)))
					.deriveFont(Font.BOLD, size);
			italicFont = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(SkyblockMod.class.getResourceAsStream(path)))
					.deriveFont(Font.ITALIC, size);
			boldItalicFont = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(SkyblockMod.class.getResourceAsStream(path)))
					.deriveFont(Font.BOLD | Font.ITALIC, size);
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}

		this.stretching = stretching;
		this.spacing = spacing;
		this.lifting = lifting;
		this.spaceWidth = spaceWidth;
		fontHeight = regularFont.getSize2D() / 2;
		fontName = regularFont.getFontName(Locale.ENGLISH);

		int[] codes = lang.getCharCodes();
		char[] chars = new char[(codes[1] - codes[0] + codes[3] - codes[2])];

		int c = 0;
		for(int i = codes[0] + 1; i <= codes[1]; i++) {
			chars[c] = (char)i;
			c++;
		}
		for(int i = codes[2] + 1; i <= codes[3]; i++) {
			chars[c] = (char)i;
			c++;
		}

		regular = new GlyphAtlas(regularFont, chars, fractionalMetrics);
		bold = new GlyphAtlas(boldFont, chars, fractionalMetrics);
		italic = new GlyphAtlas(italicFont, chars, fractionalMetrics);
		boldItalic = new GlyphAtlas(boldItalicFont, chars, fractionalMetrics);
	}

	public float renderChar(Matrix4f matrix, char c, float x, float y, boolean boldStyle, boolean italicStyle, float red, float green, float blue, float alpha) {
		GlyphAtlas current = getCurrentGP(boldStyle, italicStyle);
		return current.renderChar(matrix, c, x, y, red, green, blue, alpha, stretching) + this.spacing;
	}

	public int getTextWidth(String text) {
		final GlyphAtlas atlas = getCurrentGP(false, false);

		if (text.length() == 1) {
			final GlyphAtlas.Glyph glyph = atlas.getGlyph(text.charAt(0));
			return glyph != null ? glyph.getWidth() : 0;
		}

		int width = 0;

		for (int i = 0; i < text.length(); i++) {
			final char c = text.charAt(i);

			if (c == ' ') {
				width += (int) this.getSpaceWidth();
				continue;
			}

			final GlyphAtlas.Glyph glyph = atlas.getGlyph(c);
			width += glyph != null ? glyph.getWidth() : (int) this.spacing;

			if (i < text.length() - 1) width += (int) this.spacing;
		}

		return width;
	}

	public int getGenericHeight() {
		return this.getTextHeight("AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz");
	}

	public int getTextHeight(String text) {
		final GlyphAtlas atlas = getCurrentGP(false, false);

		if (text.length() == 1) {
			final GlyphAtlas.Glyph glyph = atlas.getGlyph(text.charAt(0));
			return glyph != null ? glyph.getHeight() : 0;
		}

		int height = 0;

		for (int i = 0; i < text.length(); i++) {
			final char c = text.charAt(i);
			final GlyphAtlas.Glyph glyph = atlas.getGlyph(c);

			height = (int) Math.max(glyph != null ? glyph.getHeight() : this.spacing, height);
		}

		return height;
	}

	public float getWidth(String text) {
		boolean boldStyle = false;
		boolean italicStyle = false;
		float width = 0.0f;

		for(int i = 0; i < text.length(); i++) {
			char c0 = text.charAt(i);

			if (c0 == 167 && i + 1 < text.length() &&
					FontRenderer.styleCodes.indexOf(text.toLowerCase(Locale.ENGLISH).charAt(i + 1)) != -1) {
				int i1 = FontRenderer.styleCodes.indexOf(text.toLowerCase(Locale.ENGLISH).charAt(i + 1));

				if(i1 < 16) {
					boldStyle = false;
					italicStyle = false;
				} else if(i1 == 17) {
					boldStyle = true;
				} else if(i1 == 20) {
					italicStyle = true;
				} else if(i1 == 21) {
					boldStyle = false;
					italicStyle = false;
				}

				i ++;
			} else {
				GlyphAtlas current = getCurrentGP(boldStyle, italicStyle);
				width += current.getWidth(c0) + spacing + stretching;
			}
		}
		return (width - spacing) / 2.0f;
	}

	public GlyphAtlas getCurrentGP(boolean boldStyle, boolean italicStyle) {
		GlyphAtlas current;
		if(boldStyle && italicStyle)
			current = boldItalic;
		else if(boldStyle)
			current = bold;
		else if(italicStyle)
			current = italic;
		else
			current = regular;
		return current;
	}

	public float getLifting() {
		return lifting;
	}

	public float getSpacing() {
		return spacing;
	}

	public float getSpaceWidth() {
		return spaceWidth;
	}

	public String getFontName() {
		return fontName;
	}

	public float getFontHeight() {
		return fontHeight;
	}

}
