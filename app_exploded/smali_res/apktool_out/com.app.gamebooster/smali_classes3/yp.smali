.class public final synthetic Lyp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LRq;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:LJW;


# direct methods
.method public synthetic constructor <init>(LRq;JJLJW;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lyp;->a:LRq;

    iput-wide p2, p0, Lyp;->b:J

    iput-wide p4, p0, Lyp;->c:J

    iput-object p6, p0, Lyp;->d:LJW;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LKE;

    move-object v0, p1

    check-cast v0, LwJ0;

    invoke-virtual {v0}, LwJ0;->a()V

    const/4 v6, 0x0

    const/16 v8, 0x68

    iget-object v1, p0, Lyp;->a:LRq;

    iget-wide v2, p0, Lyp;->b:J

    iget-wide v4, p0, Lyp;->c:J

    iget-object v7, p0, Lyp;->d:LJW;

    invoke-static/range {v0 .. v8}, LIW;->o0(LKE;LRq;JJFLJW;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
