.class public final LxO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LwI;


# direct methods
.method public synthetic constructor <init>(LwI;I)V
    .locals 0

    iput p2, p0, LxO1;->a:I

    iput-object p1, p0, LxO1;->b:LwI;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LxO1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LxO1;->b:LwI;

    iget-object v0, v0, LHO1;->Q:LYH;

    instance-of v1, v0, Lf32;

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LYH;->b(Landroid/database/Cursor;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LxO1;->b:LwI;

    invoke-virtual {v0}, LHO1;->t()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
