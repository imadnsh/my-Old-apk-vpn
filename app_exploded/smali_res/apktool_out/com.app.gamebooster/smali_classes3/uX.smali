.class public interface abstract LuX;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final U8:LHT;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LHT;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LHT;-><init>(I)V

    sput-object v0, LuX;->U8:LHT;

    return-void
.end method


# virtual methods
.method public abstract release()V
.end method
