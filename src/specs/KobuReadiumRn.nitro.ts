import type {
  HybridView,
  HybridViewMethods,
  HybridViewProps,
} from 'react-native-nitro-modules';

export interface KobuReadiumRnProps extends HybridViewProps {
  // EPUB Configuration
  epubPath: string;
}

export interface KobuReadiumRnMethods extends HybridViewMethods {}

export type KobuReadiumRn = HybridView<
  KobuReadiumRnProps,
  KobuReadiumRnMethods
>;
