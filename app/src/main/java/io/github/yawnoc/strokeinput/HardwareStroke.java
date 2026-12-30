/*
  Licensed under the GNU General Public License v3.0 (GPL-3.0-only).
  This is free software with NO WARRANTY etc. etc.,
  see LICENSE or <https://www.gnu.org/licenses/>.
*/

package io.github.yawnoc.strokeinput;

import java.util.HashMap;
import java.util.Map;

final class HardwareStroke
{
  // Only consume repeats and releases belonging to a handled key down.
  private final Map<Long, Long> downTimeFromKey = new HashMap<>();

  private static long key(final int deviceId, final int keyCode)
  {
    return ((long) deviceId << 32) | (keyCode & 0xffffffffL);
  }

  void press(final int deviceId, final int keyCode, final long downTime)
  {
    downTimeFromKey.put(key(deviceId, keyCode), downTime);
  }

  boolean isPressed(final int deviceId, final int keyCode, final long downTime)
  {
    return Long.valueOf(downTime).equals(downTimeFromKey.get(key(deviceId, keyCode)));
  }

  boolean release(final int deviceId, final int keyCode, final long downTime)
  {
    return downTimeFromKey.remove(key(deviceId, keyCode), downTime);
  }

  void clearPressedKeys()
  {
    downTimeFromKey.clear();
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
