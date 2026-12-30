/*
  Licensed under the GNU General Public License v3.0 (GPL-3.0-only).
  This is free software with NO WARRANTY etc. etc.,
  see LICENSE or <https://www.gnu.org/licenses/>.
*/

package io.github.yawnoc.strokeinput;

final class HardwareStroke
{
  private HardwareStroke()
  {
  }

  // Map the resolved character (including Shift) as in the JavaScript port.
  // A null result only means that the key does not append a stroke.
  static String strokeDigitFromKey(
    final int character,
    final boolean isNumpad,
    final boolean hasCtrlAltOrMeta
  )
  {
    if (hasCtrlAltOrMeta)
    {
      return null;
    }
    if (isNumpad && character >= '1' && character <= '5')
    {
      return String.valueOf((char) character);
    }
    return switch (character)
    {
      case 'u', 'U', 'h', 'H' -> "1";
      case 'i', 'I', 's', 'S' -> "2";
      case 'o', 'O', 'p', 'P' -> "3";
      case 'j', 'J', 'd', 'D' -> "4";
      case 'k', 'K', 'z', 'Z' -> "5";
      default -> null;
    };
  }
}
