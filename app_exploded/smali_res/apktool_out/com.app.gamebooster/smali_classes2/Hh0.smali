.class public final LHh0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSG;


# static fields
.field public static final a:LHh0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LHh0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LHh0;->a:LHh0;

    return-void
.end method


# virtual methods
.method public final getCoroutineContext()LHG;
    .locals 1

    sget-object v0, Lp00;->a:Lp00;

    return-object v0
.end method
