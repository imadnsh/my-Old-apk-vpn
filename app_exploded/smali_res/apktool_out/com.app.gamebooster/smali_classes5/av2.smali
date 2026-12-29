.class public final synthetic Lav2;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LKe0;


# static fields
.field public static final b:Lav2;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lav2;

    const-string v4, "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;"

    const/4 v5, 0x1

    const/4 v1, 0x6

    const-class v2, Lbv2;

    const-string v3, "createSchedulers"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lav2;->b:Lav2;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v1, p1

    check-cast v1, Landroid/content/Context;

    move-object v2, p2

    check-cast v2, LsD;

    move-object v6, p3

    check-cast v6, Lv62;

    check-cast p4, Landroidx/work/impl/WorkDatabase;

    move-object v3, p5

    check-cast v3, Ljd2;

    move-object v4, p6

    check-cast v4, Lrs1;

    const-string p1, "p0"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "p1"

    invoke-static {v2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "p2"

    invoke-static {v6, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "p3"

    invoke-static {p4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "p4"

    invoke-static {v3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LmM1;->a:Ljava/lang/String;

    new-instance p1, LO42;

    invoke-direct {p1, v1, p4, v2}, LO42;-><init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;LsD;)V

    const-class p2, Landroidx/work/impl/background/systemjob/SystemJobService;

    const/4 p3, 0x1

    invoke-static {v1, p2, p3}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p2

    sget-object p4, LmM1;->a:Ljava/lang/String;

    const-string p5, "Created SystemJobScheduler and enabled SystemJobService"

    invoke-virtual {p2, p4, p5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, LEi0;

    new-instance v5, LhL1;

    invoke-direct {v5, v4, v6}, LhL1;-><init>(Lrs1;Lv62;)V

    invoke-direct/range {v0 .. v6}, LEi0;-><init>(Landroid/content/Context;LsD;Ljd2;Lrs1;LhL1;Lv62;)V

    const/4 p2, 0x2

    new-array p2, p2, [LiM1;

    const/4 p4, 0x0

    aput-object p1, p2, p4

    aput-object v0, p2, p3

    invoke-static {p2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
