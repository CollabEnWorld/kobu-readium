import { View, StyleSheet, Text } from 'react-native';
import { KobuReadiumRnView } from 'kobu-readium-rn';

export default function App() {
  return (
    <View style={styles.container}>
      <Text>Test</Text>
      <KobuReadiumRnView epubPath="https://res.cloudinary.com/dzrig8i9i/raw/upload/v1760546291/The_Long_Walk_to_Freedom_Mandela_Nelson_Z-Library_cvm66k.epub" />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: 'black',
  },
});
