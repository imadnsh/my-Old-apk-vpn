.class public final synthetic LFa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lh11;Lte0;ZI)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LFa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFa;->d:Ljava/lang/Object;

    iput-object p2, p0, LFa;->e:Ljava/lang/Object;

    iput-boolean p3, p0, LFa;->b:Z

    iput p4, p0, LFa;->c:I

    return-void
.end method

.method public synthetic constructor <init>(ZLIH1;Lq82;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LFa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LFa;->b:Z

    iput-object p2, p0, LFa;->d:Ljava/lang/Object;

    iput-object p3, p0, LFa;->e:Ljava/lang/Object;

    iput p4, p0, LFa;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LFa;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFa;->d:Ljava/lang/Object;

    check-cast v0, LIH1;

    iget-object v1, p0, LFa;->e:Ljava/lang/Object;

    check-cast v1, Lq82;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LFa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-boolean v2, p0, LFa;->b:Z

    invoke-static {v2, v0, v1, p1, p2}, LY51;->b(ZLIH1;Lq82;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LFa;->d:Ljava/lang/Object;

    check-cast v0, Lh11;

    iget-object v1, p0, LFa;->e:Ljava/lang/Object;

    check-cast v1, Lte0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LFa;->c:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-boolean v2, p0, LFa;->b:Z

    invoke-static {v0, v1, v2, p1, p2}, LCg2;->f(Lh11;Lte0;ZLXB;I)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
