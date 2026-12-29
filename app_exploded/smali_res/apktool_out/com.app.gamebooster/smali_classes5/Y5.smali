.class public final synthetic LY5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LS92;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LS92;I)V
    .locals 0

    iput p3, p0, LY5;->a:I

    iput-object p1, p0, LY5;->b:Ljava/lang/String;

    iput-object p2, p0, LY5;->c:LS92;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LY5;->a:I

    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    check-cast p3, Ljava/lang/String;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LY5;->b:Ljava/lang/String;

    iget-object v1, p0, LY5;->c:LS92;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/adapty/react/AdaptyOnboardingViewManager;->b(Ljava/lang/String;LS92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LY5;->b:Ljava/lang/String;

    iget-object v1, p0, LY5;->c:LS92;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/adapty/react/AdaptyFlowViewManager;->a(Ljava/lang/String;LS92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LTi2;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
