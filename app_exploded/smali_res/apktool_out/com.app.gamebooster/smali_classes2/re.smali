.class public final Lre;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lre;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lre;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lre;->a:Lre;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    invoke-static {}, Landroid/app/Application;->getProcessName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getProcessName()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
