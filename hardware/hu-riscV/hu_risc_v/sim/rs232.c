//
// Created by thorben on 4/29/25.
//
#include "rs232.h"
#include <stdio.h>


uint32_t cycleCounter = 0;
uint32_t old_val = 0;
uint8_t state = 0;
uint8_t bitCouter = 0;
uint8_t charToPrint = 0;

unsigned char reverse_bits(unsigned char b)
{
    unsigned char   r = 0;
    unsigned        byte_len = 8;

    while (byte_len--) {
        r = (r << 1) | (b & 1);
        b >>= 1;
    }
    return r;
}

void printOut(uint32_t val) {
	cycleCounter++;
	switch(state) {
		case 0:
        	if( old_val =! val ) {
				state = 12;
				cycleCounter = 0;
			}
			break;
		case 12:
			if( cycleCounter > 2343) {
				state = 2;
				cycleCounter = 0;
			}
			break;
		case 10:
        	if( old_val =! val ) {
				state = 1;
				cycleCounter = 0;
			}
			break;
		case 1:
			if( cycleCounter > 700) {
				state = 2;
				cycleCounter = 0;
			}
			break;
		case 2:
			if( cycleCounter > 1550)
			{
				//printf("%d",val);
				charToPrint = charToPrint | val;
				charToPrint = charToPrint << 1;
                cycleCounter = 0;
				bitCouter++;

			}
			if( bitCouter > 6) {
				state = 3;
				bitCouter = 0;
				cycleCounter = 0;
                printf("%c",reverse_bits(charToPrint));
			}
			break;
		case 3:
			if( cycleCounter > 3200)
			state = 10;
			break;
	}
    old_val = val;
/*
	if(val != old_val) {
		printf("%d\n", cycleCounter);
        cycleCounter = 0;
	}

	old_val = val;
*/



}