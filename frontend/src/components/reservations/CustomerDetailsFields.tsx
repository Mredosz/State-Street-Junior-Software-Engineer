import type { CustomerDto } from "../../model/customerDto";
import FormField from "../common/FormField";

interface CustomerDetailsFieldsProps {
  customer: CustomerDto;
  onCustomerChange: (field: keyof CustomerDto, value: string) => void;
}

export default function CustomerDetailsFields({
  customer,
  onCustomerChange,
}: CustomerDetailsFieldsProps) {
  return (
    <section>
      <h2 className="mb-4 text-lg font-semibold text-gray-900">
        Customer details
      </h2>

      <div className="grid gap-5 grid-cols-2">
        <FormField
          label="First name"
          name="name"
          type="text"
          value={customer.name}
          onChange={(value) => onCustomerChange("name", value)}
        />

        <FormField
          label="Last name"
          name="surname"
          type="text"
          value={customer.surname}
          onChange={(value) => onCustomerChange("surname", value)}
        />

        <FormField
          label="Email"
          name="email"
          type="email"
          value={customer.email}
          onChange={(value) => onCustomerChange("email", value)}
        />

        <FormField
          label="Phone number"
          name="phoneNumber"
          type="tel"
          value={customer.phoneNumber}
          onChange={(value) => onCustomerChange("phoneNumber", value)}
        />

        <div className="col-span-2">
          <FormField
            label="Date of birth"
            name="birthday"
            type="date"
            value={customer.birthday}
            onChange={(value) => onCustomerChange("birthday", value)}
          />
        </div>
      </div>
    </section>
  );
}
