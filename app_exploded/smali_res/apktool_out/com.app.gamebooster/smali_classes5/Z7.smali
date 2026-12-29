.class public final LZ7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# instance fields
.field public final synthetic i:La8;

.field public final synthetic j:Landroidx/compose/ui/node/LayoutNode;


# direct methods
.method public constructor <init>(La8;Landroidx/compose/ui/node/LayoutNode;)V
    .locals 0

    iput-object p1, p0, LZ7;->i:La8;

    iput-object p2, p0, LZ7;->j:Landroidx/compose/ui/node/LayoutNode;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    iget-object v0, p0, LZ7;->i:La8;

    iget-object v1, v0, La8;->f:Landroid/graphics/Rect;

    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p1, v0, La8;->a:LT41;

    iget-object p2, v0, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object p3, p0, LZ7;->j:Landroidx/compose/ui/node/LayoutNode;

    iget p3, p3, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object p4, v0, La8;->f:Landroid/graphics/Rect;

    iget-object p1, p1, LT41;->b:Ljava/lang/Object;

    check-cast p1, Landroid/view/autofill/AutofillManager;

    invoke-virtual {p1, p2, p3, p4}, Landroid/view/autofill/AutofillManager;->requestAutofill(Landroid/view/View;ILandroid/graphics/Rect;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
