import {
  getHostComponent,
  type HybridViewProps,
} from 'react-native-nitro-modules';
import type {
  KobuReadiumRnProps,
  KobuReadiumRnMethods,
} from '../specs/KobuReadiumRn.nitro';
import type { ViewStyle } from 'react-native';
const KobuReadiumConfig = require('../../nitrogen/generated/shared/json/KobuReadiumRnConfig.json');

const CoreComponent = getHostComponent<
  KobuReadiumRnProps,
  KobuReadiumRnMethods
>('KobuReadiumRn', () => KobuReadiumConfig);

interface Props extends Omit<KobuReadiumRnProps, keyof HybridViewProps> {
  style?: ViewStyle;
}

const KobuReadiumRnView = (props: Props) => {
  return <CoreComponent {...props} />;
};

KobuReadiumRnView.displayName = 'KobuReadiumRnView';

export default KobuReadiumRnView;
