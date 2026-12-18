package ru.bonfiemod.obf;

import net.minecraft.class_1792;

public class BA {
   public final class_1792 input;
   public final int inputCount;
   public final class_1792 output;
   public final int outputCount;
   public BA(class_1792 input, int inputCount, class_1792 output, int outputCount) { this.input = input; this.inputCount = inputCount; this.output = output; this.outputCount = outputCount; }
   public class_1792 input() { return this.input; }
   public int inputCount() { return this.inputCount; }
   public class_1792 output() { return this.output; }
   public int outputCount() { return this.outputCount; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof BA)) return false; BA o = (BA) other; return java.util.Objects.equals(input, o.input) && inputCount == o.inputCount && java.util.Objects.equals(output, o.output) && outputCount == o.outputCount; }
   @Override public int hashCode() { return java.util.Objects.hash(input, inputCount, output, outputCount); }
   @Override public String toString() { return "BA[" + "input=" + input + ", " + "inputCount=" + inputCount + ", " + "output=" + output + ", " + "outputCount=" + outputCount + "]"; }

}
