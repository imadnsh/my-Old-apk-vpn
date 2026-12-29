.class public final LzK0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:LLl1;

.field public final c:LLl1;

.field public d:Z

.field public e:Ljava/lang/Object;

.field public final f:LJL0;


# direct methods
.method public constructor <init>(III)V
    .locals 1

    iput p3, p0, LzK0;->a:I

    packed-switch p3, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, LLl1;

    invoke-direct {p3, p1}, LLl1;-><init>(I)V

    iput-object p3, p0, LzK0;->b:LLl1;

    new-instance p3, LLl1;

    invoke-direct {p3, p2}, LLl1;-><init>(I)V

    iput-object p3, p0, LzK0;->c:LLl1;

    new-instance p2, LJL0;

    const/16 p3, 0x5a

    const/16 v0, 0xc8

    invoke-direct {p2, p1, p3, v0}, LJL0;-><init>(III)V

    iput-object p2, p0, LzK0;->f:LJL0;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, LLl1;

    invoke-direct {p3, p1}, LLl1;-><init>(I)V

    iput-object p3, p0, LzK0;->b:LLl1;

    new-instance p3, LLl1;

    invoke-direct {p3, p2}, LLl1;-><init>(I)V

    iput-object p3, p0, LzK0;->c:LLl1;

    new-instance p2, LJL0;

    const/16 p3, 0x1e

    const/16 v0, 0x64

    invoke-direct {p2, p1, p3, v0}, LJL0;-><init>(III)V

    iput-object p2, p0, LzK0;->f:LJL0;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(II)V
    .locals 2

    iget v0, p0, LzK0;->a:I

    packed-switch v0, :pswitch_data_0

    int-to-float v0, p1

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Index should be non-negative ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, LzK0;->b:LLl1;

    invoke-virtual {v0, p1}, LLl1;->i(I)V

    iget-object v0, p0, LzK0;->f:LJL0;

    invoke-virtual {v0, p1}, LJL0;->b(I)V

    iget-object p1, p0, LzK0;->c:LLl1;

    invoke-virtual {p1, p2}, LLl1;->i(I)V

    return-void

    :pswitch_0
    int-to-float v0, p1

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "Index should be non-negative"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1
    iget-object v0, p0, LzK0;->b:LLl1;

    invoke-virtual {v0, p1}, LLl1;->i(I)V

    iget-object v0, p0, LzK0;->f:LJL0;

    invoke-virtual {v0, p1}, LJL0;->b(I)V

    iget-object p1, p0, LzK0;->c:LLl1;

    invoke-virtual {p1, p2}, LLl1;->i(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
