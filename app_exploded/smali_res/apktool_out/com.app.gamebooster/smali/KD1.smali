.class public final synthetic LKD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:LAh0;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;II)V
    .locals 0

    iput p6, p0, LKD1;->a:I

    iput-object p1, p0, LKD1;->b:Ljava/util/List;

    iput-object p2, p0, LKD1;->c:Ljava/lang/Object;

    iput-object p3, p0, LKD1;->d:LAh0;

    iput-object p4, p0, LKD1;->e:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LKD1;->a:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0xc01

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-object v1, p0, LKD1;->b:Ljava/util/List;

    iget-object v2, p0, LKD1;->c:Ljava/lang/Object;

    iget-object v3, p0, LKD1;->d:LAh0;

    iget-object v4, p0, LKD1;->e:Ljava/lang/String;

    invoke-static/range {v1 .. v6}, LLD1;->f(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0xc01

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, LKD1;->b:Ljava/util/List;

    iget-object v1, p0, LKD1;->c:Ljava/lang/Object;

    iget-object v2, p0, LKD1;->d:LAh0;

    iget-object v3, p0, LKD1;->e:Ljava/lang/String;

    invoke-static/range {v0 .. v5}, LLD1;->g(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
