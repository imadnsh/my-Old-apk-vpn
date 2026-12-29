.class public final synthetic Lx41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBh2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/animated/NativeAnimatedModule;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/animated/NativeAnimatedModule;JI)V
    .locals 0

    iput p4, p0, Lx41;->a:I

    iput-object p1, p0, Lx41;->b:Lcom/facebook/react/animated/NativeAnimatedModule;

    iput-wide p2, p0, Lx41;->c:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final d(LN61;)V
    .locals 3

    iget v0, p0, Lx41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lx41;->b:Lcom/facebook/react/animated/NativeAnimatedModule;

    iget-wide v1, p0, Lx41;->c:J

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/animated/NativeAnimatedModule;->a(Lcom/facebook/react/animated/NativeAnimatedModule;JLN61;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lx41;->b:Lcom/facebook/react/animated/NativeAnimatedModule;

    iget-wide v1, p0, Lx41;->c:J

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/animated/NativeAnimatedModule;->c(Lcom/facebook/react/animated/NativeAnimatedModule;JLN61;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
