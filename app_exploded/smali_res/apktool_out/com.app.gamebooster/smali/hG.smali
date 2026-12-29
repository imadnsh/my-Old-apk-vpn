.class public final synthetic LhG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lq82;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lq82;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LhG;->a:Lq82;

    iput-boolean p2, p0, LhG;->b:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LhG;->a:Lq82;

    iget-boolean v1, p0, LhG;->b:Z

    invoke-static {v0, v1, p1, p2}, LCg2;->g(Lq82;ZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
