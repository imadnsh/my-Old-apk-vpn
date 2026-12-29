.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $state:LPL;


# direct methods
.method public constructor <init>(LPL;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;->$state:LPL;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LbA;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;->invoke(LbA;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LbA;LXB;I)V
    .locals 10

    const-string v0, "$this$DatePickerDialog"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x51

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    .line 2
    move-object p1, p2

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;->$state:LPL;

    const/4 v8, 0x0

    const/16 v9, 0x7e

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v7, p2

    invoke-static/range {v0 .. v9}, LNL;->b(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;LXB;II)V

    return-void
.end method
