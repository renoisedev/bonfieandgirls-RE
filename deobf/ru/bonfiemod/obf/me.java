package ru.bonfiemod.obf;

record me(
   int x,
   int y,
   int w,
   int h,
   int slotY,
   int slotH,
   int slotColumns,
   int categoryY,
   int categoryH,
   int hintY,
   boolean compact,
   int searchY,
   int searchH,
   int listY,
   int rowH,
   int rows,
   int columns
) {
   int shown() {
      return this.rows * this.columns;
   }

   int listBottom() {
      return this.listY + this.rows * (this.rowH + 4) - 4;
   }
}
