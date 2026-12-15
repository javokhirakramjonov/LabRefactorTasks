package ex3;

public class Expression {

	private enum Operator {
		CONSTANT {
			@Override
			int evaluate(Expression e) {
				return e.constant;
			}
		},
		ADD {
			@Override
			int evaluate(Expression e) {
				return e.left.evaluate() + e.right.evaluate();
			}
		},
		SUBTRACT {
			@Override
			int evaluate(Expression e) {
				return e.left.evaluate() - e.right.evaluate();
			}
		},
		MULTIPLY {
			@Override
			int evaluate(Expression e) {
				return e.left.evaluate() * e.right.evaluate();
			}
		},
		DIVIDE {
			@Override
			int evaluate(Expression e) {
				return e.left.evaluate() / e.right.evaluate();
			}
		};

		abstract int evaluate(Expression e);

		static Operator fromSymbol(char symbol) {
			switch (symbol) {
			case '+':
				return ADD;
			case '-':
				return SUBTRACT;
			case '*':
				return MULTIPLY;
			case '/':
				return DIVIDE;
			default:
				throw new IllegalArgumentException("Unknown operator: " + symbol);
			}
		}
	}

	private final Operator op;

	private final Expression left;

	private final Expression right;

	private final int constant;

	public Expression(int constant) {
		this.op = Operator.CONSTANT;
		this.constant = constant;
		this.left = null;
		this.right = null;
	}

	public Expression(char op, Expression left, Expression right) {
		this.op = Operator.fromSymbol(op);
		this.left = left;
		this.right = right;
		this.constant = 0;
	}

	public int evaluate() {
		return op.evaluate(this);
	}
}
