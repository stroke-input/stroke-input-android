/*
  Licensed under the GNU General Public License v3.0 (GPL-3.0-only).
  This is free software with NO WARRANTY etc. etc.,
  see LICENSE or <https://www.gnu.org/licenses/>.
*/

package io.github.yawnoc.strokeinput;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class HardwareStrokeTest
{
  @Test
  public void strokeDigitFromKey_matchesBothLetterLayouts()
  {
    for (final String keys : new String[] {"UIOJK", "uiojk", "HSPDZ", "hspdz"})
    {
      for (int index = 0; index < keys.length(); index++)
      {
        assertEquals(String.valueOf(index + 1), HardwareStroke.strokeDigitFromKey(keys.charAt(index), false, false));
      }
    }
  }

  @Test
  public void strokeDigitFromKey_distinguishesNumpadFromCandidateKeys()
  {
    for (char digit = '0'; digit <= '9'; digit++)
    {
      assertNull(HardwareStroke.strokeDigitFromKey(digit, false, false));
      final String expected = digit >= '1' && digit <= '5' ? String.valueOf(digit) : null;
      assertEquals(expected, HardwareStroke.strokeDigitFromKey(digit, true, false));
    }
  }

  @Test
  public void strokeDigitFromKey_ignoresShortcutsAndUnrelatedKeys()
  {
    assertNull(HardwareStroke.strokeDigitFromKey('u', false, true));
    assertNull(HardwareStroke.strokeDigitFromKey('1', true, true));
    for (final int character : new int[] {0, 'a', ' ', '.', 0xFF11, 0x10055})
    {
      assertNull(HardwareStroke.strokeDigitFromKey(character, false, false));
    }
  }
}
