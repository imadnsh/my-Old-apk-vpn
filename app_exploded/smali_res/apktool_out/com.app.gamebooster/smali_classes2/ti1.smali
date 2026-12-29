.class public final Lti1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    iput p2, p0, Lti1;->a:I

    iput-object p1, p0, Lti1;->b:Lkotlin/jvm/functions/Function2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lti1;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LsP0;

    const/4 v1, 0x2

    iget-object v2, p0, Lti1;->b:Lkotlin/jvm/functions/Function2;

    invoke-direct {v0, v2, v1}, LsP0;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, p2, v1}, LgW;->d(LYp1;Lma;Lkotlin/jvm/functions/Function2;LyF;I)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    new-instance v0, LsP0;

    const/4 v1, 0x1

    iget-object v2, p0, Lti1;->b:Lkotlin/jvm/functions/Function2;

    invoke-direct {v0, v2, v1}, LsP0;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, p2, v1}, LgW;->d(LYp1;Lma;Lkotlin/jvm/functions/Function2;LyF;I)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
