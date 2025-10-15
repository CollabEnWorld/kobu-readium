import { NitroModules } from 'react-native-nitro-modules';
import type { KobuReadiumRn } from './KobuReadiumRn.nitro';

const KobuReadiumRnHybridObject =
  NitroModules.createHybridObject<KobuReadiumRn>('KobuReadiumRn');

export function multiply(a: number, b: number): number {
  return KobuReadiumRnHybridObject.multiply(a, b);
}
