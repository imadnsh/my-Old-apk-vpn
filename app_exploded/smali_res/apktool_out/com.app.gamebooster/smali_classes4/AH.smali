.class public final LAH;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ld02;


# direct methods
.method public synthetic constructor <init>(Ld02;I)V
    .locals 0

    iput p2, p0, LAH;->i:I

    iput-object p1, p0, LAH;->j:Ld02;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LAH;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lvi0;

    iget-object v0, p0, LAH;->j:Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    check-cast p1, LBI1;

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lvi0;

    iget-object v0, p0, LAH;->j:Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    check-cast p1, LBI1;

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
