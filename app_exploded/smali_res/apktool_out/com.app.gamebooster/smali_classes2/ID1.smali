.class public final synthetic LID1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LJs2;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LJs2;Ljava/util/Map;ZLjava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LID1;->a:LJs2;

    iput-object p2, p0, LID1;->b:Ljava/lang/Object;

    iput-boolean p3, p0, LID1;->c:Z

    iput-object p4, p0, LID1;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0xd81

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, LID1;->a:LJs2;

    iget-object v1, p0, LID1;->b:Ljava/lang/Object;

    iget-boolean v2, p0, LID1;->c:Z

    iget-object v3, p0, LID1;->d:Ljava/lang/String;

    invoke-static/range {v0 .. v5}, LLD1;->d(LJs2;Ljava/util/Map;ZLjava/lang/String;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
