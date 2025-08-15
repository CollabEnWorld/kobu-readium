import { getHostComponent } from 'react-native-nitro-modules';
const KobuReadiumRnConfig = require('../nitrogen/generated/shared/json/KobuReadiumRnConfig.json');
import type {
  KobuReadiumRnMethods,
  KobuReadiumRnProps,
} from './KobuReadiumRn.nitro';

export const KobuReadiumRnView = getHostComponent<
  KobuReadiumRnProps,
  KobuReadiumRnMethods
>('KobuReadiumRn', () => KobuReadiumRnConfig);
