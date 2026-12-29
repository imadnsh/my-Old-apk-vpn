.class public final LNX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;


# instance fields
.field public final synthetic a:I

.field public final b:LpQ1;

.field public final c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p3, p0, LNX;->a:I

    packed-switch p3, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNX;->b:LpQ1;

    iput-object p2, p0, LNX;->c:Lkotlin/jvm/functions/Function1;

    return-void

    :pswitch_0
    const-string p3, "sequence"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNX;->b:LpQ1;

    iput-object p2, p0, LNX;->c:Lkotlin/jvm/functions/Function1;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    iget v0, p0, LNX;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LMX;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LMX;-><init>(LNX;B)V

    return-object v0

    :pswitch_0
    new-instance v0, LMX;

    invoke-direct {v0, p0}, LMX;-><init>(LNX;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
