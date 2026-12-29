.class public final synthetic LX8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Lh11;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/Long;Lh11;I)V
    .locals 0

    .line 1
    const/4 p5, 0x1

    iput p5, p0, LX8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LX8;->b:J

    iput-object p3, p0, LX8;->d:Ljava/lang/Object;

    iput-object p4, p0, LX8;->c:Lh11;

    return-void
.end method

.method public synthetic constructor <init>(Lwd1;Lh11;JI)V
    .locals 0

    .line 2
    const/4 p5, 0x0

    iput p5, p0, LX8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX8;->d:Ljava/lang/Object;

    iput-object p2, p0, LX8;->c:Lh11;

    iput-wide p3, p0, LX8;->b:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LX8;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX8;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/Long;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x181

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-wide v1, p0, LX8;->b:J

    iget-object v4, p0, LX8;->c:Lh11;

    invoke-static/range {v1 .. v6}, LGz0;->o(JLjava/lang/Long;Lh11;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LX8;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lwd1;

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v2, p0, LX8;->c:Lh11;

    iget-wide v3, p0, LX8;->b:J

    invoke-static/range {v1 .. v6}, Lb9;->a(Lwd1;Lh11;JLXB;I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
