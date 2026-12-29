.class public abstract LoE0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic b:[LqF0;


# instance fields
.field public final a:LHF1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LoE0;

    const-string v2, "moduleData"

    const-string v3, "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LoE0;->b:[LqF0;

    return-void
.end method

.method public constructor <init>(LrE0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Li2;

    const/16 v1, 0x15

    invoke-direct {v0, p1, v1}, Li2;-><init>(Ljava/lang/Object;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    iput-object p1, p0, LoE0;->a:LHF1;

    return-void
.end method
