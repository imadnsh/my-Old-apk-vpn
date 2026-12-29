.class public final LwM1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ltd1;

.field public static final synthetic e:[LqF0;


# instance fields
.field public final a:LO;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LwM1;

    const-string v2, "scopeForOwnerModule"

    const-string v3, "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LwM1;->e:[LqF0;

    new-instance v0, Ltd1;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ltd1;-><init>(I)V

    sput-object v0, LwM1;->d:Ltd1;

    return-void
.end method

.method public constructor <init>(LO;LV02;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwM1;->a:LO;

    iput-object p3, p0, LwM1;->b:Lkotlin/jvm/functions/Function1;

    new-instance p1, LvM1;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p3}, LvM1;-><init>(Ljava/lang/Object;I)V

    check-cast p2, LyR0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, LvR0;

    invoke-direct {p3, p2, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, LwM1;->c:LvR0;

    return-void
.end method
