/*
  Copyright 2025--2026 Conway
  Licensed under the GNU General Public License v3.0 (GPL-3.0-only).
  This is free software with NO WARRANTY etc. etc.,
  see LICENSE or <https://www.gnu.org/licenses/>.
*/

package io.github.yawnoc.strokeinput;

import android.content.Context;
import android.util.AttributeSet;

import com.google.android.material.switchmaterial.SwitchMaterial;

import io.github.yawnoc.utilities.Stringy;

/*
  A switch for toggling optional candidates.
*/
public class OptionalCandidatesSwitch
  extends SwitchMaterial
{
  public OptionalCandidatesSwitch(Context context, AttributeSet attributes)
  {
    super(context, attributes);
  }

  public void setRangeText(MainActivity.OptionalCandidateRange optionalCandidateRange)
  {
    final int minimumCodePoint = Stringy.getFirstCodePoint(optionalCandidateRange.minimumCandidate);
    final int maximumCodePoint = Stringy.getFirstCodePoint(optionalCandidateRange.maximumCandidate);

    final String unicodeRangeStart = Stringy.toUnicodeNotation(minimumCodePoint);
    final String unicodeRangeToEnd =
            (maximumCodePoint == minimumCodePoint)
              ? ""
              : "–" + Stringy.toUnicodeNotation(maximumCodePoint); // separated by U+2013 EN DASH

    final String switchText = unicodeRangeStart + unicodeRangeToEnd + "\n" + optionalCandidateRange.characters;

    super.setText(switchText);
  }
}
