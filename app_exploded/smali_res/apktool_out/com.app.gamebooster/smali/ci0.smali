.class public final Lci0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lci0$a;
    }
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:LWl0;

.field public final b:Lnm0;

.field public final c:LpD;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lci0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lci0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;Lnm0;LpD;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lci0;->a:LWl0;

    iput-object p2, p0, Lci0;->b:Lnm0;

    iput-object p3, p0, Lci0;->c:LpD;

    return-void
.end method


# virtual methods
.method public final a(Lsv1;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lci0;->b:Lnm0;

    check-cast v0, LgT;

    invoke-virtual {v0}, LgT;->a()Llm0;

    move-result-object v0

    sget-object v1, Llm0;->Android:Llm0;

    sget-object v2, LTi2;->a:LTi2;

    if-ne v0, v1, :cond_1

    :try_start_0
    iget-object v0, p0, Lci0;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "com.google.android.gms"

    const/16 v3, 0x80

    invoke-virtual {v0, v1, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-virtual {v1, v0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/String;

    const-string v1, "Market"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    xor-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, p0, Lci0;->c:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getDisableGMSMissingPrompt()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getUserRejectedGMSUpdate()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v1, Lei0;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3}, Lei0;-><init>(Lci0;LyF;)V

    invoke-static {v0, v1, p1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_1

    return-object p1

    :cond_1
    :goto_1
    return-object v2
.end method
