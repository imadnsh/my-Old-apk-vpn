.class public final synthetic Lns1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/content/pm/ResolveInfo;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/pm/ResolveInfo;ZLjava/lang/String;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lns1;->a:Landroid/content/Context;

    iput-object p2, p0, Lns1;->b:Landroid/content/pm/ResolveInfo;

    iput-boolean p3, p0, Lns1;->c:Z

    iput-object p4, p0, Lns1;->d:Ljava/lang/String;

    iput-wide p5, p0, Lns1;->e:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lq72;

    sget-object v0, LsC2;->f:LBB;

    iget-boolean v1, p0, Lns1;->c:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    new-instance v5, Lv92;

    iget-wide v1, p0, Lns1;->e:J

    invoke-direct {v5, v1, v2}, Lv92;-><init>(J)V

    iget-object v1, p0, Lns1;->a:Landroid/content/Context;

    iget-object v2, p0, Lns1;->b:Landroid/content/pm/ResolveInfo;

    iget-object v4, p0, Lns1;->d:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, LBB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Lq72;->close()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
