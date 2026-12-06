import { useState } from 'react';
import { StatusBar } from 'expo-status-bar';
import { NavigationContainer } from '@react-navigation/native';
import {
  createDrawerNavigator,
  DrawerContentScrollView,
  DrawerItem,
} from '@react-navigation/drawer';
import { GestureHandlerRootView } from 'react-native-gesture-handler';
import {
  Button,
  Keyboard,
  ScrollView,
  StyleSheet,
  Text,
  TextInput,
  View,
} from 'react-native';
import AboutScreen from './AboutScreen';

const Drawer = createDrawerNavigator();

function MainScreen({ navigation }) {
  const [hours, setHours] = useState('');
  const [hourlyRate, setHourlyRate] = useState('');
  const [taxRate, setTaxRate] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');

  function calculatePay() {
    Keyboard.dismiss();

    const inputs = [hours, hourlyRate, taxRate].map(
      (value) => value.trim().replace(',', '.')
    );
    const [worked, rate, percent] = inputs.map(Number);

    const invalidInput = inputs.some(
      (value) => !/^(\d+(\.\d*)?|\.\d+)$/.test(value)
    );

    if (
      invalidInput ||
      ![worked, rate, percent].every(Number.isFinite) ||
      percent > 100
    ) {
      setResult(null);
      setError('Enter valid hours and hourly rate, and a tax rate from 0 to 100.');
      return;
    }

    const pay = Math.min(worked, 40) * rate;
    const overtimePay = Math.max(worked - 40, 0) * rate * 1.5;
    const totalPay = pay + overtimePay;
    const tax = pay * (percent / 100);

    if (!Number.isFinite(totalPay)) {
      setResult(null);
      setError('Enter smaller numbers.');
      return;
    }

    setError('');
    setResult({ pay, overtimePay, totalPay, tax });
  }

  return (
    <ScrollView
      contentContainerStyle={styles.container}
      keyboardShouldPersistTaps="handled"
    >
      <Text>Hours worked</Text>
      <TextInput
        style={styles.input}
        keyboardType="decimal-pad"
        value={hours}
        onChangeText={setHours}
      />

      <Text>Hourly rate ($)</Text>
      <TextInput
        style={styles.input}
        keyboardType="decimal-pad"
        value={hourlyRate}
        onChangeText={setHourlyRate}
      />

      <Text>Tax rate (%)</Text>
      <TextInput
        style={styles.input}
        keyboardType="decimal-pad"
        value={taxRate}
        onChangeText={setTaxRate}
      />

      <Button title="Calculate" onPress={calculatePay} />

      {error !== '' && <Text style={styles.error}>{error}</Text>}

      {result && (
        <View style={styles.results}>
          <Text>Pay: ${result.pay.toFixed(2)}</Text>
          <Text>Overtime pay: ${result.overtimePay.toFixed(2)}</Text>
          <Text>Total pay: ${result.totalPay.toFixed(2)}</Text>
          <Text>Tax: ${result.tax.toFixed(2)}</Text>
        </View>
      )}
    </ScrollView>
  );
}

function DrawerMenu(props) {
  const { navigation, state } = props;

  return (
    <DrawerContentScrollView {...props}>
      {state.routes.map((route, index) => (
        <DrawerItem
          key={route.key}
          label={route.name}
          focused={state.index === index}
          onPress={() => {
            navigation.navigate(route.name);
            navigation.closeDrawer();
          }}
        />
      ))}
    </DrawerContentScrollView>
  );
}

export default function App() {
  return (
    <GestureHandlerRootView style={styles.root}>
      <StatusBar style="dark" />

      <NavigationContainer>
        <Drawer.Navigator
          initialRouteName="Main"
          backBehavior="initialRoute"
          drawerContent={(props) => <DrawerMenu {...props} />}
        >
          <Drawer.Screen
            name="Main"
            component={MainScreen}
            options={{ title: 'Pay Calculator' }}
          />
          <Drawer.Screen name="About" component={AboutScreen} />
        </Drawer.Navigator>
      </NavigationContainer>
    </GestureHandlerRootView>
  );
}

const styles = StyleSheet.create({
  root: {
    flex: 1,
  },
  container: {
    flexGrow: 1,
    backgroundColor: '#fff',
    padding: 20,
  },
  input: {
    borderWidth: 1,
    borderColor: '#999',
    borderRadius: 6,
    padding: 10,
    marginTop: 5,
    marginBottom: 12,
  },
  error: {
    marginTop: 12,
    color: 'red',
  },
  results: {
    marginTop: 16,
    gap: 6,
  },
  footer: {
    marginTop: 'auto',
    paddingTop: 24,
  },
});